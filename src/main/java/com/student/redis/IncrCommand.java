package com.student.redis;

/** INCR key: adds 1 to a number stored as a string. Replies with the new value. */
public class IncrCommand implements Command {

    private final Store store;

    public IncrCommand(Store store) {
        this.store = store;
    }

    @Override
    public String execute(String[] args) {
        if (args.length != 2) {
            return Replies.wrongArgs("INCR");
        }
        try {
            return Replies.integer(store.incr(args[1]));
        } catch (WrongTypeException e) {
            return e.getMessage();
        } catch (NumberFormatException | ArithmeticException e) {
            return Replies.NOT_AN_INTEGER;
        }
    }

    @Override
    public boolean isWrite() {
        return true; // saved to data.aof, so it survives a restart
    }
}
