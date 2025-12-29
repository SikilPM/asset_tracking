package com.asset.assettracking;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Asset {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
 private long id;
 public long getId() {
	return id;
}
 public void setId(long id) {
	this.id = id;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public String getType() {
	return type;
 }
 public void setType(String type) {
	this.type = type;
 }
 public String getStatus() {
	return status;
 }
 public void setStatus(String status) {
	this.status = status;
 }
 public boolean isDeleted() {
	return isDeleted;
 }
 public void setDeleted(boolean isDeleted) {
	this.isDeleted = isDeleted;
 }
 private String name;
 private String type;
 private String status;
 private boolean isDeleted = false;
}
