
public enum Marca {
    PepeWear, LaCostera, Flor_del_taronger
}


class CanNotMergeBrandsException extends RuntimeException {
    public CanNotMergeBrandsException(String msg) { super(msg); }
}

class NotExistEnougthItemException extends RuntimeException {
    public NotExistEnougthItemException(String msg) { super(msg); }
}

class ShowRoomNotOpenException extends Exception {
    public ShowRoomNotOpenException(String msg) { super(msg); }
}