package Practice8;

public class Month {
    public String[] months = {"январь", "февраль", "март", "апрель", "май",
            "июнь", "июль", "август", "сентябрь", "октябрь", "ноябрь", "декабрь"};
    public int[] dom = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private final int number;
    private int year;

    public Month(String numberStr) {
        try {
            int number = Integer.parseInt(numberStr);
            if (number < 1 || number > 12) {
                throw new ArrayIndexOutOfBoundsException("Номер месяца должен быть от 1 до 12");
            }
            this.number = number - 1;  // Индекс месяца в массиве (0-based)
        } catch (NumberFormatException e) {
            throw new ArrayIndexOutOfBoundsException("Номер месяца должен быть целым числом");
        }
    }
    public Month(String numberStr, String yearStr) {
        try {
            int number = Integer.parseInt(numberStr);
            if (number < 1 || number > 12) {
                throw new ArrayIndexOutOfBoundsException("Номер месяца должен быть от 1 до 12");
            }
            this.number = number - 1;  // Индекс месяца в массиве (0-based)
        } catch (NumberFormatException e) {
            throw new ArrayIndexOutOfBoundsException("Номер месяца должен быть целым числом");
        }
        try {
            this.year = Integer.parseInt(yearStr);
            if (this.year == 0) {
                throw new ArrayIndexOutOfBoundsException("Год должен быть ненулевым целым числом");
            }
        } catch (NumberFormatException e) {
            throw new ArrayIndexOutOfBoundsException("Год должен быть целым числом");
        }
    }
    public String getMonth() {
        return months[number];
    }

    public int getDom() {
        return dom[number];
    }
    public void setDom(int domi) {
        dom[number] = domi;
    }
    public boolean getVis() {
        return ((this.year > 0 && this.year % 4 == 0 && (this.year  % 100 != 0 || this.year % 400 == 0)) || (this.year < 0 && (Math.abs(this.year) - 1) % 4 == 0 && ( ((Math.abs(this.year) - 1)  % 100 != 0 || (Math.abs(this.year) - 1) % 400 == 0))));
    }
}

