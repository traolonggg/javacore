package day7;
public class News implements INews {
    public int id;
    public String title;
    public String PublishDate;
    public String Author;
    public String Content;
    public float AverageRate;
    private int[] rates = {1,2,3};
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getPublishDate() {
        return PublishDate;
    }
    public void setPublishDate(String publishDate) {
        PublishDate = publishDate;
    }
    public String getAuthor() {
        return Author;
    }
    public void setAuthor(String author) {
        Author = author;
    }
    public String getContent() {
        return Content;
    }
    public void setContent(String content) {
        Content = content;
    }
    public float getAverageRate() {
        return AverageRate;
    }
    public int[] getRates() {
        return rates;
    }
    public void setRates(int[] rates) {
        this.rates = rates;
    }
    @Override
    public void display() {
        System.out.println(title + PublishDate + Author + Content + AverageRate);
    }
    @Override
    public float calculate() {
        // TODO Auto-generated method stub
        AverageRate = (float) ((rates[0]+ rates[1] + rates[2])/3) ;
        return AverageRate;
    }
    
}
