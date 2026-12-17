package com.jai.service;

import java.util.List;
import java.util.Optional;

import com.jai.exception.LabelNotFoundException;
import com.jai.exception.UserException;
import com.jai.model.Label;

public interface LabelService {

	Label getOrCreateLabel(String labelName);

	Optional<Label> getLabelById(Long labelId);

	List<Label> getAllLabels();

	List<Label> getLabelsCreatedByUser(Long userId) throws UserException;

	void updateLabel(Long labelId, Label updatedLabel) throws LabelNotFoundException;

	void deleteLabel(Long labelId);
}