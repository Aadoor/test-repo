

public class Products {
    public int id;
    public String Name;
    public String location;
    public String category;
    public localdatetime Buying_date;

    public String exp_date;
    public double buying_cost;
    public float weight;

    @Override
    public String toString() {
        return "Products [id=" + id + ", Name=" + Name + "\n" + ", location=" + location + ", category=" + category
                + ", Buying_date=" + Buying_date + ", exp_date=" + exp_date + ", buying_cost=" + buying_cost
                + ", weight=" + weight + "]";
    }

}