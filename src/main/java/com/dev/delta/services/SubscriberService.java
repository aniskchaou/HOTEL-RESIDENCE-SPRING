package com.dev.delta.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.delta.entities.Subscriber;
import com.dev.delta.repositories.SubscriberRepository;

@Service
public class SubscriberService {

	@Autowired
	private SubscriberRepository subcriberRepository;

	/**
	 * getSubcribers
	 * 
	 * @return
	 */
	public List<Subscriber> getSubcribers() {
		return subcriberRepository.findAll();
	}

	/**
	 * getCount
	 * 
	 * @return
	 */
	public long getCount() {
		return subcriberRepository.count();
	}

	/**
	 * save
	 * 
	 * @param subcriber
	 */
	public void save(Subscriber subcriber) {
		subcriberRepository.save(subcriber);
	}

	public Subscriber findById(Long id) {
		return subcriberRepository.findById(id).orElse(null);
	}

	public Subscriber update(Long id, Subscriber subscriber) {
		subscriber.setId(id);
		return subcriberRepository.save(subscriber);
	}

	public void delete(Long id) {
		subcriberRepository.deleteById(id);
	}

}
