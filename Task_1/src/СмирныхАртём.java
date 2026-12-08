class MutableDate {
    private int year;

    public MutableDate(int year) {
        this.year = year;
    }

    public MutableDate(MutableDate other) {
        this(other.year);
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return Integer.toString(year);
    }
}

final class ImmutableDate {
    private final MutableDate date;

    public ImmutableDate(MutableDate date) {
        this.date = new MutableDate(date);
    }

    public MutableDate getDate() {
        return new MutableDate(date);
    }

    @Override
    public String toString() {
        return date.toString();
    }
}


public class СмирныхАртём {
    public static void main(String[] args) {
        MutableDate original = new MutableDate(1990);
        ImmutableDate immutable = new ImmutableDate(original);
        System.out.println(immutable);

        original.setYear(2000);
        System.out.println(immutable);

        immutable.getDate().setYear(3000);
        System.out.println(immutable);
    }
}