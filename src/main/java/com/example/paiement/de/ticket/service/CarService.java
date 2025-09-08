package com.example.paiement.de.ticket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.CarDto;
import com.example.paiement.de.ticket.dto.request.CarRequest;

import com.example.paiement.de.ticket.entity.Car;

import jakarta.servlet.http.HttpServletRequest;



@Service
public interface CarService {


    public  Car createCar(CarRequest carRequest,HttpServletRequest request) ;

        List<CarDto> findAll();
        List<CarDto> AfficherCar(HttpServletRequest request);
}
