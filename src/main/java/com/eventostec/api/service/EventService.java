package com.eventostec.api.service;

import com.amazonaws.services.s3.AmazonS3;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.domain.event.EventResponseDTO;
import com.eventostec.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class EventService {
    @Autowired
    private AmazonS3 s3Client;

    @Value("${aws.bucket.name}")
    private String bucketName;
    @Autowired
    private EventRepository eventRepository;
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
        return  eventPage.map(event -> new EventResponseDTO(event.getId(),event.getTitle(), event.getDescription(),event.getDate(),"","", event.getRemote(),event.getEventUrl())).stream().toList();
    }

    public List<EventResponseDTO> getUpcomingEvents(int page, int size){
        Date date = new Date();
        Pageable pageable = PageRequest.of(page,size);
        Page<Event> eventPage = this.eventRepository.findUpcomingEvents(pageable, date);
        return eventPage.map(event -> new EventResponseDTO(event.getId(),event.getTitle(), event.getDescription(),event.getDate(),"","", event.getRemote(),event.getEventUrl())).stream().toList();
    }
}
