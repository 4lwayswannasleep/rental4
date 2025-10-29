package com.vladislav.rental.entity;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Объект недвижимости")
public class Property {
    @Schema(description = "Уникальный идентификатор", example = "1")
    private Long id;
    
    @Schema(description = "Название объекта", example = "Luxury Apartment", required = true)
    private String title;
    
    @Schema(description = "Адрес объекта", example = "Central Avenue, 25", required = true)
    private String address;
    
    @Schema(description = "Стоимость аренды в месяц", example = "50000.0", required = true)
    private Double price;
    
    @Schema(description = "Площадь объекта (кв.м)", example = "85.0", required = true)
    private Double area;
    
    @Schema(description = "Количество комнат", example = "3", required = true)
    private Integer rooms;
    
    @Schema(description = "Доступен для аренды", example = "true")
    private Boolean available = true;

    // Конструктор без параметров (ОБЯЗАТЕЛЬНО для Swagger)
    public Property() {
    }

    // Конструктор со всеми параметрами
    public Property(Long id, String title, String address, Double price, Double area, Integer rooms, Boolean available) {
        this.id = id;
        this.title = title;
        this.address = address;
        this.price = price;
        this.area = area;
        this.rooms = rooms;
        this.available = available;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public Double getArea() { return area; }
    public void setArea(Double area) { this.area = area; }
    
    public Integer getRooms() { return rooms; }
    public void setRooms(Integer rooms) { this.rooms = rooms; }
    
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
}