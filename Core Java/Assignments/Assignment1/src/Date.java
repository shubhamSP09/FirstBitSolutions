
class Date
{
    int day;
    int month;
    int year;
    String dow;

    Date()
    {
        day = 1;
        month = 1;
        year = 2000;
        dow = "Saturday";
    }

    Date(int day, int month, int year, String dow)
    {
        this.day = day;
        this.month = month;
        this.year = year;
        this.dow = dow;
    }

    void setDay(int day)
    {
        this.day = day;
    }

    int getDay()
    {
        return day;
    }

    void setMonth(int month)
    {
        this.month = month;
    }

    int getMonth()
    {
        return month;
    }

    void setYear(int year)
    {
        this.year = year;
    }

    int getYear()
    {
        return year;
    }

    void setDow(String dow)
    {
        this.dow = dow;
    }

    String getDow()
    {
        return dow;
    }

    void display()
    {
        System.out.println("Day: " + day);
        System.out.println("Month: " + month);
        System.out.println("Year: " + year);
        System.out.println("Day of Week: " + dow);
    }

    public String toString()
    {
        return day + "/" + month + "/" + year + " " + dow;
    }
}

class Test
{
    public static void main(String args[])
    {
        Date d1 = new Date();
        Date d2 = new Date(12, 12, 2026, "Saturday");

        d1.display();

        System.out.println(d2);
        System.out.println("Hashcode: " + d2.hashCode());
    }
}
