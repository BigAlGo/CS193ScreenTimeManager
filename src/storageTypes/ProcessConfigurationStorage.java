package storageTypes;

import java.io.IOException;
import java.util.ArrayList;

import managers.DataManager;

public class ProcessConfigurationStorage {
    private ArrayList<String> entryTypes;
    private ArrayList<String> entryCategories;
    private ArrayList<ProcessConfiguration> allConfigs;
    public ProcessConfigurationStorage() {
        entryTypes = new ArrayList<>();
        entryCategories = new ArrayList<>();
        allConfigs = new ArrayList<>();
    }

    /// Makes sure all local variables are updated with the new config
    public void addNewConfig(ProcessConfiguration newConfig) {
        if (!entryTypes.contains(newConfig.getType())) {
            entryTypes.add(newConfig.getType());
        }
        if (newConfig.getCategory() != null && !entryCategories.contains(newConfig.getCategory())) {
            entryTypes.add(newConfig.getCategory());
        }
        if (!allConfigs.contains(newConfig)) {
            allConfigs.add(newConfig);
        }
    }

    /// For adding many configs at the same time
    public void addNewConfig(ProcessConfiguration... newConfigs) {
        for (ProcessConfiguration newConfig : newConfigs) {
            addNewConfig(newConfig);
        }
    }

    /// Allows for appending another ProcessConfigurationStorage file to this one
    public void addOtherFullStorage(ProcessConfigurationStorage newStorage) {
        addNewConfig(newStorage.getAllConfigs().toArray(new ProcessConfiguration[0]));
    }


    public ArrayList<String> getEntryTypes() {
        return entryTypes;
    }

    public ArrayList<String> getEntryCategories() {
        return entryCategories;
    }

    public ArrayList<ProcessConfiguration> getAllConfigs() {
        return allConfigs;
    }
}
