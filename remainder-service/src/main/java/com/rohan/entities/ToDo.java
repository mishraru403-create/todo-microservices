package com.rohan.entities;

import com.rohan.monitors.ToDoEntityListener;
import com.rohan.validation.ValidEntity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import com.rohan.validation.CheckIsValid;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;

/**
 * To Do entity
 * @author rohan
 */
@Entity
@CheckIsValid
@EntityListeners(ToDoEntityListener.class)
public class ToDo implements ValidEntity, Cloneable {
    
    public enum TodoStatus { DONE, PENDING }

    @Id
    @GeneratedValue
    private long id;

    @NotNull
    @Size(min = 2, max = 256)
    private String caption;
    
    @Column(nullable = false)
    private String userEmail;
            
    private String description;
    
    @Generated(GenerationTime.INSERT) //ALWAYS, UPDATE
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdat;
    
    private int priority;
    
    private TodoStatus status = TodoStatus.PENDING;

    @Version
    private long version;

    @OneToMany(
            cascade = CascadeType.ALL, 
            mappedBy = "todo", 
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private Set<Attachment> files = new HashSet<>();

    //We shouldn’t default to CascadeType.ALL because the CascadeType.REMOVE might 
    //end-up deleting more than we’re expecting even if the relation be related to other register. 
    @ManyToMany(
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "todo_category",
            joinColumns = {
                @JoinColumn(
                        name = "todo_id",
                        referencedColumnName = "id"
                )
            },
            inverseJoinColumns = {
                @JoinColumn(
                        name = "category_id",
                        referencedColumnName = "id"
                )
            }
    )
    private List<Category> categories = new ArrayList<>();;

    public ToDo() {
    }
    
    public ToDo(String email, String caption, String description, int priority) {
        this.caption = caption;
        this.description = description;
        this.priority = priority;
        this.userEmail = email;
    }

    public ToDo(ToDo todo, List<Category> categories, Set<Attachment> files, TodoStatus status) {
        this(todo.getUserEmail(), todo.getCaption(), todo.getDescription(), todo.getPriority());
        this.categories = Collections.unmodifiableList(categories);
        this.files = Collections.unmodifiableSet(files);
        this.status = status;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
    
    
    public void setCategories(List<Category> categories){
        this.categories = Collections.unmodifiableList(categories);
    }
    
    public void setAttachments(Set<Attachment> files){
        this.files = Collections.unmodifiableSet(files);
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setFiles(Set<Attachment> files) {
        this.files = files;
    }

    public void setVersion(long version) {
        this.version = version;
    }
    
    
    public void setStatus(TodoStatus status){
        this.status = status;
    }

    public TodoStatus getStatus(){
        return status;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCaption() {
        return caption;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }
    
    @JsonIgnore
    public Set<Attachment> getAttachments() {
        return new HashSet<>(files);
    }
    
    @JsonIgnore
    public List<Category> getCategories() {
        return new ArrayList<>(categories);
    }

    public long getVersion() {
        return version;
    }

    public Date getCreatedat() {
        return createdat;
    }

    public void setCreatedat(Date createdat) {
        this.createdat = createdat;
    }
    
    @Override
    public boolean isValid() {
        if (this.priority <= 10) {
            return true;
        }
        return (this.description != null && !this.description.isEmpty());
    }

    @Override
    public String toString() {
        return "ToDo{" + "id=" + id + ", caption=" + caption + ", description=" + description + ", priority=" + priority + ", done=" + status + ", version=" + version + '}';
    }

}

