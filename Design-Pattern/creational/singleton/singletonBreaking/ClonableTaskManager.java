package singletonBreaking;

public class ClonableTaskManager implements Cloneable {
    private static final ClonableTaskManager instance = new ClonableTaskManager();

    private ClonableTaskManager() {
    }

    public static ClonableTaskManager getInstance() {
        return instance;
    }

    // @Override
    // protected Object clone() throws CloneNotSupportedException {
    // return super.clone();
    // }

    // Add this block to protect it from cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

}
