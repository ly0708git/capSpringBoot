package com.sap.demo;

public class BookText {
    public Integer id;
    public String locale;
    public String title;
    public String descr;

    // 手动添加 Setter (Spring Batch 反射需要)
    public void setID(Integer id) { this.id = id; }
    public void setLocale(String locale) { this.locale = locale; }
    public void setTitle(String title) { this.title = title; }
    public void setDescr(String descr) { this.descr = descr; }
}