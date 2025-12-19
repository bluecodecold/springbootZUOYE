package com.property.management.entity;

import java.util.Date;

public class RepairOrder {

    private House house;      // 房屋信息

    private User repairman;   // 维修人员信息

    private Long id;           // 工单ID
    private Long userId;       // 业主ID
    private Long houseId;      // 房屋ID
    private String title;      // 工单标题
    private String content;    // 工单内容
    private Integer status;    // 工单状态（0待处理，1处理中，2已完成）
    private Long assignTo;     // 分配给的维修人员ID
    private Date handleTime;   // 处理时间
    private Date completionTime; // 完成时间
    private Date createTime;   // 创建时间
    private String comments;   // 业主或维修人员评论

    // 关联对象
    private User user;         // 业主对象

    // =================== Getter & Setter ===================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getHouseId() { return houseId; }
    public void setHouseId(Long houseId) { this.houseId = houseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Long getAssignTo() { return assignTo; }
    public void setAssignTo(Long assignTo) { this.assignTo = assignTo; }

    public Date getHandleTime() { return handleTime; }
    public void setHandleTime(Date handleTime) { this.handleTime = handleTime; }

    public Date getCompletionTime() { return completionTime; }
    public void setCompletionTime(Date completionTime) { this.completionTime = completionTime; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public House getHouse() { return house; }
    public void setHouse(House house) { this.house = house; }

    public User getRepairman() { return repairman; }
    public void setRepairman(User repairman) { this.repairman = repairman; }
}
