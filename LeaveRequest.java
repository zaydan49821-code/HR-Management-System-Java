package finalAd;

public class LeaveRequest {
    private String leaveId;
    private String employeeId;
    private LeaveType leaveType;             // Enum
    private String startDate;
    private String endDate;
    private ApprovalStatus approvalStatus;   // Enum

    public LeaveRequest(String leaveId, String employeeId, LeaveType leaveType,
                        String startDate, String endDate, ApprovalStatus approvalStatus) {
        this.leaveId = leaveId;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.approvalStatus = approvalStatus;
    }
 
    // Getters
    public String getLeaveId() { return leaveId; }
    public String getEmployeeId() { return employeeId; }
    public LeaveType getLeaveType() { return leaveType; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public ApprovalStatus getApprovalStatus() { return approvalStatus; }

    // Setter
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
