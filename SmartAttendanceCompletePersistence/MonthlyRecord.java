
class MonthlyRecord {
    private String month;
    private int totalClasses;
    private int attendedClasses;

    public MonthlyRecord(String month, int totalClasses, int attendedClasses) {
        this.month = month;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
    }

    public String getMonth() { return month; }
    public int getTotalClasses() { return totalClasses; }
    public int getAttendedClasses() { return attendedClasses; }
}
