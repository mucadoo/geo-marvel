package com.geomarvel.entities;

import com.geomarvel.adapters.TimestampAdapter;
import lombok.Data;

import javax.persistence.*;
import javax.xml.bind.annotation.*;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.io.Serializable;
import java.sql.Timestamp;

@XmlRootElement(name = "position")
@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@Table(name = "position")
@Data
public class Position implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "position_id")
    @SequenceGenerator(name = "positionGenerator", sequenceName = "position_id_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "positionGenerator")
    private int id;

    @XmlElement(name = "timestamp")
    @XmlJavaTypeAdapter(TimestampAdapter.class)
    private Timestamp timestamp;

    @XmlElement(name = "user_id")
    @Column(name = "position_user_id")
    private int userId;

    @XmlElement(name = "latitude")
    @Column(name = "latitude")
    private String latitude;

    @XmlElement(name = "longitude")
    @Column(name = "longitude")
    private String longitude;

    public Position() {
    }

}
