package library.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "loan")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_type")
    private String itemType;

    @Column(name = "start_date")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "due_date")
    @Temporal(TemporalType.DATE)
    private Date dueDate;

    @Column(name = "return_date")
    @Temporal(TemporalType.DATE)
    private Date returnDate;

    @Column(name = "member_email")
    private String memberEmail;

    @Column(name = "is_vip_member")
    private Boolean isVipMember;

    public Loan() {}

    public Loan(String itemType, Date startDate, Date dueDate, String memberEmail, Boolean isVipMember) {
        this.itemType = itemType;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.memberEmail = memberEmail;
        this.isVipMember = isVipMember;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public String getMemberEmail() { return memberEmail; }
    public void setMemberEmail(String memberEmail) { this.memberEmail = memberEmail; }
    public Boolean getIsVipMember() { return isVipMember; }
    public void setIsVipMember(Boolean vipMember) { isVipMember = vipMember; }
}
