package com.property.management.entity;

import java.util.Date;

public class Announcement {
    private Long id;
    private String title;
    private String content;
    private Date createTime;

    // ⬇️⬇️⬇️ 必须有下面这些 Getter 和 Setter 方法 ⬇️⬇️⬇️
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; } // 必须有这个
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; } // 必须有这个
    public void setContent(String content) { this.content = content; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}