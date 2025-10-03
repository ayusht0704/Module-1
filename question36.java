class Time{
    int hours;
    int minutes;

    Time(int h ,int m){ // Constructor to initialize hours and minutes
        this.hours = h;// 'this' keyword refers to the current object
        this.minutes = m;//
    }

    Time subtract(Time t2){// Method to subtract another Time object from the current one
        int h = this.hours - t2.hours;// Subtract hours
        int m = this.minutes - t2.minutes;// Subtract minutes

        if(m<0){// If minutes are negative, adjust hours and minutes
            m += 60;// Add 60 minutes to minutes
            h--;// Decrease hours by 1
        }
        return new Time(h,m);
    }
    void display(){
        System.out.println("Time :"+hours+"hours "+minutes+" minutes");
    }
}
public class question36{
    public static void main(String[] args) {
        Time t1 = new Time(5, 30);
        Time t2 = new Time(2, 45);
        Time result = t1.subtract(t2);
        result.display();
    }
}