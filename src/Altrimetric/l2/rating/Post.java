package Altrimetric.l2.rating;

public class Post {
    private String postId;
    private int posrtRating;

    public Post(String postId, int posrtRating) {
        this.postId = postId;
        this.posrtRating = posrtRating;
    }

    public String getPostId() {
        return postId;
    }

    public void setPostId(String postId) {
        this.postId = postId;
    }

    public int getPosrtRating() {
        return posrtRating;
    }

    public void setPosrtRating(int posrtRating) {
        this.posrtRating = posrtRating;
    }

    @Override
    public String toString() {
        return "Post{" +
                "postId='" + postId + '\'' +
                ", posrtRating=" + posrtRating +
                '}';
    }
}
