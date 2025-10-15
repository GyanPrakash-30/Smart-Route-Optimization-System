package Backend.model;

public class User
{
    //Member Variable of User.java class
    private String e;
    private String n;
    private String p;

    //Parameterized Constructor taking values from SignupPage.java
    public User(String email,String name,String pass)
    {
        //Initialized member Variable with data from SignupPage
        this.e=email;
        this.n=name;
        this.p=pass;
    }

    //Getters for Private  member Variable of this class
    public String getEmail()
    {
        return e; //Return value of Email to the UserDao.java class
    }
    public String getName()
    {
        return n; //Return value of Name to the UserDao.java class
    }
    public String getPassword()
    {
        return p; //Return value of Password to the UserDao.java class
    }
}
