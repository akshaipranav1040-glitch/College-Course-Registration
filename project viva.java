public void enrollStudent(Student s, Course c) { 
    if (c.getAvailableSeats() > 0 && s.getTotalCredits() + c.getCredits() <= 20) { 
        s.addCourse(c); 
        c.decrementSeats(); 
        System.out.println("Enrollment Successful!"); 
    } else { 
        System.out.println("Enrollment Failed: Limit exceeded or no seats."); 
    } 
}