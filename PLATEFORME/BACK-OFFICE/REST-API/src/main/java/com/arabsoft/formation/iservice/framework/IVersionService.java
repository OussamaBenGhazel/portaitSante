package com.arabsoft.formation.iservice.framework;

import java.io.IOException;
import java.util.List;

import com.arabsoft.formation.model.framework.Version;

public interface IVersionService {
    List<Version> listVersion() throws IOException;
}
