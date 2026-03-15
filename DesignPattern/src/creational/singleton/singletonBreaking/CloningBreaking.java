package singletonBreaking;

public class CloningBreaking {
    public static void main(String[] args) {

        ClonableTaskManager instance1 = ClonableTaskManager.getInstance();
        ClonableTaskManager instance2;
        try {
            instance2 = (ClonableTaskManager) instance1.clone();

            System.out.println(instance1.hashCode());
            System.out.println(instance2.hashCode());
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }

    }
}
