package review;

public class CafeReviewSystem {

 
    String cafeName;
    String location;
    double rating;
    String review;

    public String getCafeName() {
        return cafeName;
    }

    public void setCafeName(String cafeName) {
        this.cafeName = cafeName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    
    public CafeReviewSystem(String cafeName, String location,
                            double rating, String review) {

        this.cafeName = cafeName;
        this.location = location;
        this.rating = rating;
        this.review = review;
    }

   
    public void displayCafeInfo() {

        System.out.println("Cafe Name: " + this.cafeName);
        System.out.println("Location: " + this.location);
        System.out.println("Rating: " + this.rating);
        System.out.println("Review: " + this.review);
    }

    
    public static void main(String[] args) {

        CafeReviewSystem cafe1 = new CafeReviewSystem(
            "Kaldi's Coffee",
            "Addis Ababa",
            4.5,
            "Good coffee and excellent service"
        );

        CafeReviewSystem cafe2 = new CafeReviewSystem(
            "Bunna Bet",
            "Addis Ababa",
            4.6,
            "Traditional Ethiopian coffee experience"
        );

        CafeReviewSystem cafe3 = new CafeReviewSystem(
            "Mokarar Coffee",
            "Addis Ababa",
            4.4,
            "Rich coffee and welcoming service"
        );

        CafeReviewSystem cafe4 = new CafeReviewSystem(
            "Aroma Coffee",
            "Addis Ababa",
            4.2,
            "Nice coffee and comfortable atmosphere"
        );

        CafeReviewSystem cafe5 = new CafeReviewSystem(
            "Milk and Honey Cafe",
            "Addis Ababa",
            4.5,
            "Good drinks and friendly service"
        );

        CafeReviewSystem cafe6 = new CafeReviewSystem(
            "Five Loaves Cafe",
            "Addis Ababa",
            4.3,
            "Enjoyable cafe experience"
        );

        CafeReviewSystem cafe7 = new CafeReviewSystem(
            "Tomoca Coffee",
            "Piazza, Addis Ababa",
            4.7,
            "Excellent traditional Ethiopian coffee"
        );

        CafeReviewSystem cafe8 = new CafeReviewSystem(
            "Garden of Coffee",
            "Addis Ababa",
            4.6,
            "Fresh coffee and beautiful environment"
        );

        CafeReviewSystem cafe9 = new CafeReviewSystem(
            "Five Loaves Cafe Bole",
            "Bole, Addis Ababa",
            4.4,
            "Friendly service and relaxing atmosphere"
        );

        cafe1.displayCafeInfo();
        System.out.println();

        cafe2.displayCafeInfo();
        System.out.println();

        cafe3.displayCafeInfo();
        System.out.println();

        cafe4.displayCafeInfo();
        System.out.println();

        cafe5.displayCafeInfo();
        System.out.println();

        cafe6.displayCafeInfo();
        System.out.println();

        cafe7.displayCafeInfo();
        System.out.println();

        cafe8.displayCafeInfo();
        System.out.println();

        cafe9.displayCafeInfo();
        System.out.println();
    }
}
