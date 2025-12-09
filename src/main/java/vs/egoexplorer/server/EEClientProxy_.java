package vs.egoexplorer.server;

import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.entities.TestResult;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

public interface EEClientProxy_ extends Remote {
    boolean userExists(String username);
    boolean checkPassword(String username, String password);
    void createUser(String username, String password);
    List<TestResult> getTestResultsForUser(String username);
    void saveTest(Test test) throws RemoteException;
    List<Test> getOpenTests(String usernamen) throws RemoteException;
    void saveResult(TestResult result, String username) throws RemoteException, SQLException;
    List<Test> getTestsSince(long timeStamp) throws RemoteException, SQLException;
    PersonalityType savePersonalityType(PersonalityType type) throws RemoteException, SQLException;
    boolean login(String username) throws RemoteException;
    void logout(String username) throws RemoteException;
}
