package domainLogic;

import contract.Uploader;

public class ImplUploader implements Uploader {

    private String name;

    public ImplUploader(String name){
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }


}
