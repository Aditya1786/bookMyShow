package com.aditya.bookMyShow.model.theatre;

import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.show.Show;
import jakarta.persistence.*;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "theatre")
public class Theatre {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  private String name;

  @OneToMany(mappedBy = "theatre", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Screen> screen;
}
