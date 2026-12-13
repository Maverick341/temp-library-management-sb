package com.library.service;

import java.util.List;

import com.library.dtos.PublisherResponse;

public interface PublisherService {
	List<PublisherResponse> getPublishersByCountry(String country);
}
