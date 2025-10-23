package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int device;
    protected int price;
    protected String ip;
    public Device(int id, int price, String ip) {
        this.device = id;
        this.price = price;
        this.ip = ip;
    }
    public abstract String getDeviceType();

    @Override
    public String sprint() {
        String ipInfo = (ip != null) ? ip : "не задан";
        return "Устройство ID: " + device +
               ", Тип: " + getDeviceType() +
               ", Цена: " + price +
               " руб., IP: " + ipInfo;
    }
    public int getDevice() { return device; }
    public int getPrice() { return price; }
    public String getIp() { return ip; }
    public void setDevice(int device) { this.device = device; }
    public void setPrice(int price) { this.price = price; }
    public void setIp(String ip) { this.ip = ip; }
    public int split() {
        return 0;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device1 = (Device) o;
        return device == device1.device &&
               price == device1.price &&
               java.util.Objects.equals(ip, device1.ip);
    }
    @Override
    public int hashCode() {
        return java.util.Objects.hash(device, price, ip);
    }
}
