/*
* -----------------------------------------------------------------------------
* 
* Copyright <2024> <algorithms365>
* 
* Professional Coding Skills Workshops
* 
* Licensed under the MIT License:
*  
* https://opensource.org/licenses/MIT
* 
* For more information about algorithms365:
* Visit Our Skills Website: https://skills.algorithms365.com/
* Our Company Website: https://algorithms365.com/
*
* For Regular Updates Follow & Subscribe Us on Our Social Media Platforms:
* Instagram: https://www.instagram.com/algorithms365/
* YouTube: https://www.youtube.com/@algorithms365
* Facebook: https://www.facebook.com/algorithms365 
* Twitter(X): https://x.com/algorithms365
* LinkedIn: https://www.linkedin.com/company/algorithms365-technologies-llp/
* 
* Join Our Communities:
* WhatsApp: https://chat.whatsapp.com/K1K7wDMEXG0DJhqMCxFtht
* Telegram: https://t.me/+hyVHXek9WM0zNWQ1
* 
* -----------------------------------------------------------------------------
*/
public class Student {
    
    private static int count = 0;
    public String Name;
    public int Age;
    private String Course;
    private int ID;
    protected String Hometown;

    // Constructor method will not have any return type including void
    // Constructor is a special function or method to create objects
    public Student(String name, int age, String course, String hometown)
    {
        this.Name = name;
        this.Age = age;
        this.Course = course;
        this.Hometown = hometown;

        this.register();
    }

    //Constructor which doesn't take any input parameters or function argument 
    public Student()
    {

    }

    // Special function constructor which only takes name as input
    public Student(String name)
    {
        this.Name = name;
    }

    public String getName()
    {
        return this.Name;
    }

    public int getAge()
    {
        return this.Age;
    }
    
    public String getCourse()
    {
        return this.Course;
    }

    public String getHometown()
    {
        return this.Hometown;
    }

    // Register the student and retuns the ID
    private int register()
    {
        count++;
        this.ID = count;        
        return this.ID;
    }

    private void updateName(String name)
    {
        this.Name = name;
    }

    protected void updateAge(int age)
    {
        this.Age = age;
    }
}
