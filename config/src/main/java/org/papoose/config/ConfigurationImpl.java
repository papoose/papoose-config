// SPDX-FileCopyrightText: the original author or authors
// SPDX-License-Identifier: Apache-2.0

package org.papoose.config;

import org.osgi.service.cm.Configuration;

import java.io.IOException;
import java.util.Dictionary;
import java.util.logging.Logger;

/** The Papoose implementation of an OSGi Configuration Admin {@link Configuration} object. */
public class ConfigurationImpl implements Configuration {
    private static final String CLASS_NAME = ConfigurationImpl.class.getName();
    private static final Logger LOGGER = Logger.getLogger(CLASS_NAME);

    public String getPid() {
        return null; // TODO: Implement this method.
    }

    @SuppressWarnings("rawtypes")
    public Dictionary getProperties() {
        return null; // TODO: Implement this method.
    }

    @Override
    @SuppressWarnings("rawtypes")
    public void update(Dictionary properties) throws IOException {
        // TODO: Implement this method.
    }

    @Override
    public void delete() throws IOException {
        // TODO: Implement this method.
    }

    public String getFactoryPid() {
        return null; // TODO: Implement this method.
    }

    @Override
    public void update() throws IOException {
        // TODO: Implement this method.
    }

    @Override
    public void setBundleLocation(String bundleLocation) {
        // TODO: Implement this method.
    }

    public String getBundleLocation() {
        return null; // TODO: Implement this method.
    }
}
