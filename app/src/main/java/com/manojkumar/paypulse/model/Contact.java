/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.model;

import java.io.Serializable;

public class Contact implements Serializable {
    private String id;
    private String name;
    private String handle;
    private String initial;
    private String avatarColorHex;

    public Contact(String id, String name, String handle, String initial, String avatarColorHex) {
        this.id = id;
        this.name = name;
        this.handle = handle;
        this.initial = initial;
        this.avatarColorHex = avatarColorHex;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getHandle() { return handle; }
    public String getInitial() { return initial; }
    public String getAvatarColorHex() { return avatarColorHex; }
}
