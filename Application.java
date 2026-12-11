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
public class Application {

    public static void main(String[] args)
    {
        int demo = 5; // creating an integer object and assigning the value 5 , allocated in the stack
        
        // Declared the variable newStudent and create an object of type Student 
        Student newStudent = new Student(); // Heap memory dynamic memory allocation

        // Access the public varirables of the class and update values 
        newStudent.Name = "Ram";
        newStudent.Age = 50;

        newStudent.Hometown = "Bengaluru";

        // newStudent.ID = 1; You can't access private variable like this, compiler won't allow

        // access or invoke or calling public methods of the class for the object new Student
        System.out.println("Student name is " + newStudent.getName());
        System.out.println("Student name age is  " + newStudent.getAge());

        // newStudent.updateName("Sita"); You can't access private method like this

        // Run time error NullPointerException 
        Student secondStudent = null;
        if (secondStudent != null)
        {
            secondStudent.Name = "Sita";  // Dead code, this will never be executed
        }

        // Creating another student object with constructor taking input
        secondStudent = new Student("Sita", 45, "Science", "Bengaluru");
        System.out.println("Student name is " + secondStudent.getName());
        System.out.println("Student  age is  " + secondStudent.getAge());
        System.out.println("Student course is  " + secondStudent.getCourse());


        BookManagement operations = new BookManagement();        
        Book book1 = new Book("PCS", 
                                "Mahesh Arali", 
                                "Coding", 
                                "1");

        operations.checkoutBook(secondStudent, book1);
        operations.checkoutBook(newStudent, book1);

        operations.returnBook(newStudent, book1);
        operations.returnBook(secondStudent, book1);

        // this is another method problem Sloving

        //Employee newEmployee = new Employee();
        //newEmployee.setName("vivek");
        //newEmployee.setRole("Software developer");
        //newEmployee.setDepartment("IT");

        
        Employee newEmployee = new Employee("vivek", "software", "It");

        
        

        System.out.println("Empolyee name is " + newEmployee.getName());
        System.out.println("Empolyee role is " + newEmployee.getRole());
    }
}