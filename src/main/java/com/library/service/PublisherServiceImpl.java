package com.library.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.library.dtos.PublisherResponse;
import com.library.entities.Publisher;
import com.library.repository.PublisherRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly=true)
@RequiredArgsConstructor
public class PublisherServiceImpl implements PublisherService {
	private final PublisherRepository publisherRepository;
	private final ModelMapper modelMapper;

	@Override
	public List<PublisherResponse> getPublishersByCountry(String country) {
		// TODO Auto-generated method stub
		return publisherRepository.findByCountry(country)
				.stream()
				.map(publisher -> modelMapper.map(publisher, PublisherResponse.class))
				.toList();
	}

}
