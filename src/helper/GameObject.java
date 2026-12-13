package helper;

import helper.Position;

public interface GameObject {
    Position getPosition();
    void move();
    String getName();
}
