public class Policy
{
    private int policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    public Policy()
    {
        policyNumber = 0;
        providerName = "";
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }

    public Policy(int number, String provider, String first, 
                  String last, int a, String smoking, 
                  double h, double w)
    {
        policyNumber = number;
        providerName = provider;
        firstName = first;
        lastName = last;
        age = a;
        smokingStatus = smoking;
        height = h;
        weight = w;
    }

    public void setPolicyNumber(int number)
    {
        policyNumber = number;
    }

    public void setProviderName(String provider)
    {
        providerName = provider;
    }

    public void setFirstName(String first)
    {
        firstName = first;
    }

    public void setLastName(String last)
    {
        lastName = last;
    }

    public void setAge(int a)
    {
        age = a;
    }

    public void setSmokingStatus(String smoking)
    {
        smokingStatus = smoking;
    }

    public void setHeight(double h)
    {
        height = h;
    }

    public void setWeight(double w)
    {
        weight = w;
    }

    public int getPolicyNumber()
    {
        return policyNumber;
    }

    public String getProviderName()
    {
        return providerName;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public int getAge()
    {
        return age;
    }

    public String getSmokingStatus()
    {
        return smokingStatus;
    }

    public double getHeight()
    {
        return height;
    }

    public double getWeight()
    {
        return weight;
    }

    public double getBMI()
    {
        if (height == 0)
        {
            return 0.0;
        }

        return (weight * 703) / (height * height);
    }

    public double getPolicyPrice()
    {
        double price = 600.0;
        double bmi = getBMI();

        if (age > 50)
        {
            price += 75;
        }

        if (smokingStatus.equalsIgnoreCase("smoker"))
        {
            price += 100;
        }

        if (bmi > 35)
        {
            price += (bmi - 35) * 20;
        }

        return price;
    }
}