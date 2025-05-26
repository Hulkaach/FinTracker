package com.skillbox.data.model.transactions;

import com.skillbox.data.model.Commentable;
import com.skillbox.data.model.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class CommentableTransactions extends Transaction implements Commentable {
    private List<String> comments;

    public void addComment(String comment) {
        comments.add(comment);
    }

    @Override
    public List<String> getComments() {
        return comments;
    }
}