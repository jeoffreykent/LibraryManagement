package com.jlama.librarymanagement.util;

import java.beans.PropertyDescriptor;
import java.util.Arrays;

import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;

public class JpaUtil {

	public static String[] getNullPropertyNames(Object source) {
		BeanWrapper src = new BeanWrapperImpl(source);
		
		return Arrays.stream(src.getPropertyDescriptors())
				.map(PropertyDescriptor::getName)
				.filter(name -> src.getPropertyValue(name) == null)
				.toArray(String[]::new);
	}
}
