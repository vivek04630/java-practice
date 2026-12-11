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
class Employee {
    private String Name;
    private String Role;
    private String Department;

    public Employee() {
    }

    public Employee(String name) {
        this.Name = name;
    }

    public Employee(String name, String role, String department) {
        this.Name = name;
        this.Role = role;
        this.Department = department;
    }

   // public void setName(String name) {
   //     this.Name = name;
   // }

   // public void setRole(String role) {
   //     this.Role = role;
   //}

   // public void setDepartment(String department) {
   //     this.Department = department;
   // }

    public String getName()
    {
        return Name;
    }

    public String getRole()
    {
        return Role;
    }

    public String getDepartment()
    {
        return Department;
    }

    
}
