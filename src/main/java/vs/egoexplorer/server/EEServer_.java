package vs.egoexplorer.server;

import vs.egoexplorer.entities.PersonalityType;
import vs.egoexplorer.entities.Test;
import vs.egoexplorer.entities.TestResult;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.List;

public interface EEServer_ extends Remote {
        boolean userExists(String username) throws RemoteException, SQLException;
        boolean checkPassword(String username, String password) throws RemoteException, SQLException;
        void createUser(String username, String password) throws RemoteException, SQLException;
        List<Test> getOpenTests(String user) throws RemoteException, SQLException;
        List<TestResult> getTestResultsForUser(String username) throws RemoteException, SQLException;
        void saveTest(Test test) throws RemoteException, SQLException;
        void saveResult(TestResult result, String username) throws RemoteException, SQLException;
        List<Test> getTestsSince(long timeStamp) throws RemoteException, SQLException;
        PersonalityType savePersonalityType(PersonalityType type) throws RemoteException, SQLException;
        boolean login(String username) throws RemoteException;
        void logout(String username) throws RemoteException;
}
