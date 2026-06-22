package com.eventostec.api.service;

import com.amazonaws.services.s3.AmazonS3;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.domain.event.EventResponseDTO;
import com.eventostec.api.repositories.AddressRepository;
import com.eventostec.api.repositories.EventRepository;
import org.joda.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.time.ZoneId;
import java.util.*;

@Service
public class EventService {
    @Autowired
    private AmazonS3 s3Client;

    @Value("${aws.bucket.name}")
    private String bucketName;
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private AddressService addressService;

    public Event createEvent(EventRequestDTO data){
        String imgUrl = null;
        if (data.image() != null){
            imgUrl = this.uploadImg(data.image());
        }
        Event newEvent = new Event();
        newEvent.setDescription(data.description());
        newEvent.setEventUrl(data.event_url());
        newEvent.setTitle(data.title());
        newEvent.setRemote(data.remote());
        newEvent.setDate(new Date(data.date()));
        newEvent.setImgUrl(imgUrl);

        eventRepository.save(newEvent);
        if (!data.remote()){
            this.addressService.createAddress(data,newEvent);
        }

        return newEvent;
    }


    public  String uploadImg(MultipartFile multipartFile){
        String filename = UUID.randomUUID() + "-"+ multipartFile.getOriginalFilename();
        try {
            File file = this.converterMultipartToFile(multipartFile);
            s3Client.putObject(bucketName,filename,file);
            file.delete();
            return  s3Client.getUrl(bucketName, filename).toString();
        }catch (Exception e){
            System.out.println("Erro ao subir o arquivo: "+ e);
            return null;
        }


    }

    private File converterMultipartToFile(MultipartFile multipartFile) throws Exception{
        File convFile = new File(Objects.requireNonNull(multipartFile.getOriginalFilename()));
        FileOutputStream fos = new FileOutputStream(convFile);
        fos.write(multipartFile.getBytes());
        fos.close();
        return convFile;

    }
    public List<EventResponseDTO> getEvents(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<Event> eventPage = this.eventRepository.findAll(pageable);
        return eventPage.map(event -> new EventResponseDTO(event.getId(),event.getTitle(),
                event.getDescription()
                ,event.getDate()
                ,event.getAddress() != null ? event.getAddress().getCity() : ""
                ,event.getAddress() != null ? event.getAddress().getUf() : ""
                , event.getRemote()
                ,event.getEventUrl()
        )).stream().toList();
    }

    public List<EventResponseDTO> getUpcomingEvents(int page, int size){
        Date date = new Date();
        Pageable pageable = PageRequest.of(page,size);
        Page<Event> eventPage = this.eventRepository.findUpcomingEvents(pageable, date);
        return eventPage.map(event -> new EventResponseDTO(event.getId(),event.getTitle(),
                event.getDescription()
                ,event.getDate()
                ,event.getAddress() != null ? event.getAddress().getCity() : ""
                ,event.getAddress() != null ? event.getAddress().getUf() : ""
                , event.getRemote()
                ,event.getEventUrl()
        )).stream().toList();
    }

    public List<EventResponseDTO> getFiltredEvents(int page, int size, String title, String city, String uf, Date startDate, Date endDate){

        title = (title != null)? title: "";
        city = (city != null)? city: "";
        uf = (uf != null)? uf: "";
        startDate = (startDate != null)? startDate: new Date();
        LocalDateTime futureDateTime = LocalDateTime.now().plusYears(10);
        if (endDate == null) {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, 10);
            endDate = cal.getTime();
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<Event> eventPage = this.eventRepository.findFilteredEvents(new Date(),title,city,uf,startDate,endDate, pageable);
        return eventPage.map(event -> new EventResponseDTO(event.getId(),event.getTitle(),
                event.getDescription()
                ,event.getDate()
                ,event.getAddress() != null ? event.getAddress().getCity() : ""
                ,event.getAddress() != null ? event.getAddress().getUf() : ""
                , event.getRemote()
                ,event.getEventUrl()
        )).stream().toList();
    }
}
