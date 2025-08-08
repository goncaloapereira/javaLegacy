package novabase.itij.autoonline.data;

import novabase.itij.autoonline.data.auto._AutoOnlineMap;

public class AutoOnlineMap extends _AutoOnlineMap {

    private static AutoOnlineMap instance;

    private AutoOnlineMap() {}

    public static AutoOnlineMap getInstance() {
        if(instance == null) {
            instance = new AutoOnlineMap();
        }

        return instance;
    }
}
