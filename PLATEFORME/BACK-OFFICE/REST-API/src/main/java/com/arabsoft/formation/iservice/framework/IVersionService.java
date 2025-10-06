package com.arabsoft.specifique.digimeh.iservice.framework;

import java.io.IOException;
import java.util.List;

import com.arabsoft.specifique.digimeh.model.framework.Version;

public interface IVersionService {
    List<Version> listVersion() throws IOException;
}
