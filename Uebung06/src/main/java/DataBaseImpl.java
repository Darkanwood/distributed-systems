import java.rmi.RemoteException;
import java.util.Map;
import java.util.Objects;
import java.util.ArrayList;

public class DataBaseImpl implements DataBase {

    /**
     * 
     */
    private final Map<Integer, String> records = new java.util.LinkedHashMap<>();

    @Override
    public synchronized String getRecord(int index) throws RemoteException {
        return records.get(index);

    }

    @Override
    public synchronized void addRecord(int index, String record) throws RemoteException {
        if (!records.containsKey(index)) {
            records.put(index, record);
        }
    }

    @Override
    public synchronized int getSize() throws RemoteException {
        return records.size();
    }

    @Override
    public synchronized int[] getIndex(String record) throws RemoteException {
        ArrayList<Integer> finalList = new ArrayList<>();

        for (Map.Entry<Integer, String> entry : records.entrySet()) {
            if (Objects.equals(entry.getValue(), record)) {
                finalList.add(entry.getKey());
            }
        }

        int[] result = new int[finalList.size()];

        for (int i = 0; i < finalList.size(); i++) {
            result[i] = finalList.get(i);
        }

        return result;
    }

    @Override
    public synchronized DBResult getRecordObj(int index) throws RemoteException {
        DBResult result;
        String city;
        if (records.containsKey(index)) {
            city = records.get(index);
            result = new DBResult();

            result.setKey(index);
            result.setValue(city);
        } else {
            result = null;
        }

        return result;
    }

}