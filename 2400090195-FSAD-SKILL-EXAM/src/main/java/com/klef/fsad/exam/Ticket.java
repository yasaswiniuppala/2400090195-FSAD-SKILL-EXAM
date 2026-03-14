package com.klef.fsad.exam;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ticket_table")
public class Ticket {
    @Id
    @Column(name = "ticket_id")
    private int id;

    @Column(name = "ticket_name", nullable = false, length = 100)
    private String name;

    @Column(name = "ticket_date")
    private Date date;

    @Column(name = "ticket_status", nullable = false, length = 50)
    private String status;

    @Column(name = "ticket_description", length = 250)
    private String description;

    @Column(name = "ticket_priority", length = 30)
    private String priority;

    public Ticket() {}

    public Ticket(int id, String name, Date date, String status, String description, String priority) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.description = description;
        this.priority = priority;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", description='" + description + '\'' +
                ", priority='" + priority + '\'' +
                '}';
    }
}
