package com.generics.entity;

import java.util.Objects;


public class Laptop {
	private int id;
	private String name;

	public Laptop(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Laptop(int id) {
		super();
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);  // to make both object have same HASHCODE if id matches
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Laptop other = (Laptop) obj;
		return id == other.id; // when id of both the object is equal then return true
	}

	@Override
	public String toString() {
		return "Laptop [id=" + id + ", name=" + name + "]";
	}
}