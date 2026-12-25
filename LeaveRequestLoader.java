package finalAd;

public class LeaveRequestLoader extends AbstractFileLoader<LeaveRequest> {
    @Override
    protected LeaveRequest parseLine(String[] p) {
        try {
            if (p.length < 6) {
                System.out.println("the data was missin (LeaveRequest) " + String.join(", ", p));
                return null;
            }

            String leaveId = p[0].trim();
            String empId   = p[1].trim();
            LeaveType type = safeLeaveType(p[2]);
            String start   = (p[3] == null || p[3].isBlank()) ? "UNKNOWN" : p[3].trim();
            String end     = (p[4] == null || p[4].isBlank()) ? "UNKNOWN" : p[4].trim();
            ApprovalStatus status = safeApprovalStatus(p[5]);

            return new LeaveRequest(leaveId, empId, type, start, end, status);
        } catch (Exception e) {
            System.out.println("Can't read the line (LeaveRequest): " + String.join(", ", p));
            return null;
        } 
    }

    private LeaveType safeLeaveType(String val) {
        if (val == null || val.isBlank()) return LeaveType.UNPAID; 
        try {
            return LeaveType.valueOf(val.trim().toUpperCase());
        } catch (Exception e) {
            return LeaveType.UNPAID; 
        }
    }

    private ApprovalStatus safeApprovalStatus(String val) {
        if (val == null || val.isBlank()) return ApprovalStatus.PENDING;
        try {
            return ApprovalStatus.valueOf(val.trim().toUpperCase());
        } catch (Exception e) {
            return ApprovalStatus.PENDING;
        }
    }
}
