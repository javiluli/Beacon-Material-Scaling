<div align="center">
<img src='./public/icon.png' width='180' />

# Beacon Material Scaling

![Minecraft Version](https://img.shields.io/badge/Minecraft-1.21.1-2E7D32?style=for-the-badge&logo=minecraft&logoColor=white)
![Loader](https://img.shields.io/badge/Loader-NeoForge-E65100?style=for-the-badge&logo=forge&logoColor=white)
![Configuration](https://img.shields.io/badge/Configuration-No%20Config-455A64?style=for-the-badge)

</div>

---

**Beacon Material Scaling** redefines beacon progression by rewarding the use of precious materials. Tired of Iron being just as good as Netherite? This mod changes that.

## ✨ Features

- **🏆 Material-Based Progression:** Higher-tier blocks (Gold, Emerald, Diamond, and Netherite) now grant significant range bonuses.
- **👁️ Range Visualizer:** Includes a new button in the Beacon GUI to toggle a 3D preview of the effect's reach.
- **🚀 Ultra Lightweight:** Pure Mixin-based implementation. No new blocks, no entities, and zero performance impact.
- **🔧 Vanilla Compatible:** Perfectly safe to add to existing worlds.

---

## 📏 Range Comparison

### Iron

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/iron_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9</td>
    <td>20</td>
    <td>+0</td>
    <td>20</td>
    <td>41</td>
  </tr>
  <tr>
    <td>5x5 = 25</td>
    <td>30</td>
    <td>+0</td>
    <td>30</td>
    <td>61</td>
  </tr>
  <tr>
    <td>7x7 = 49</td>
    <td>40</td>
    <td>+0</td>
    <td>40</td>
    <td>81</td>
  </tr>
  <tr>
    <td>9x9 = 81</td>
    <td>50</td>
    <td>+0</td>
    <td>50</td>
    <td>101</td>
  </tr>
</table>

### Gold

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/gold_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9</td>
    <td>20</td>
    <td>+5</td>
    <td>25</td>
    <td>51</td>
  </tr>
  <tr>
    <td>5x5 = 25</td>
    <td>30</td>
    <td>+5</td>
    <td>40</td>
    <td>81</td>
  </tr>
  <tr>
    <td>7x7 = 49</td>
    <td>40</td>
    <td>+5</td>
    <td>55</td>
    <td>111</td>
  </tr>
  <tr>
    <td>9x9 = 81</td>
    <td>50</td>
    <td>+5</td>
    <td>70</td>
    <td>141</td>
  </tr>
</table>

### Emerald

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/emerald_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9</td>
    <td>20</td>
    <td>+10</td>
    <td>30</td>
    <td>61</td>
  </tr>
  <tr>
    <td>5x5 = 25</td>
    <td>30</td>
    <td>+10</td>
    <td>50</td>
    <td>101</td>
  </tr>
  <tr>
    <td>7x7 = 49</td>
    <td>40</td>
    <td>+10</td>
    <td>70</td>
    <td>141</td>
  </tr>
  <tr>
    <td>9x9 = 81</td>
    <td>50</td>
    <td>+10</td>
    <td>90</td>
    <td>181</td>
  </tr>
</table>

### Diamond

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/diamond_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9</td>
    <td>20</td>
    <td>+15</td>
    <td>35</td>
    <td>71</td>
  </tr>
  <tr>
    <td>5x5 = 25</td>
    <td>30</td>
    <td>+15</td>
    <td>60</td>
    <td>121</td>
  </tr>
  <tr>
    <td>7x7 = 49</td>
    <td>40</td>
    <td>+15</td>
    <td>95</td>
    <td>191</td>
  </tr>
  <tr>
    <td>9x9 = 81</td>
    <td>50</td>
    <td>+15</td>
    <td>110</td>
    <td>221</td>
  </tr>
</table>

### Netherite

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/netherite_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9</td>
    <td>20</td>
    <td>+20</td>
    <td>40</td>
    <td>81</td>
  </tr>
  <tr>
    <td>5x5 = 25</td>
    <td>30</td>
    <td>+20</td>
    <td>70</td>
    <td>141</td>
  </tr>
  <tr>
    <td>7x7 = 49</td>
    <td>40</td>
    <td>+20</td>
    <td>100</td>
    <td>201</td>
  </tr>
  <tr>
    <td>9x9 = 81</td>
    <td>50</td>
    <td>+20</td>
    <td>130</td>
    <td>261</td>
  </tr>
</table>

### Block mix

<table border="1">
  <tr>
    <th rowspan="5">
      <img src="./public/mix_pyramid.png" alt="Imagen" style="height:140px">
    </th>
    <th>Blocks per level</th>
    <th>Base Radius</th>
    <th>Bonus</th>
    <th>Final Radius</th>
    <th>Diameter</th>
  </tr>
  <tr>
    <td>3x3 = 9 (netherite)</td>
    <td>20</td>
    <td>+20</td>
    <td>40</td>
    <td>81</td>
  </tr>
  <tr>
    <td>5x5 = 25 (gold)</td>
    <td>30</td>
    <td>+5</td>
    <td>55</td>
    <td>111</td>
  </tr>
  <tr>
    <td>7x7 = 49 (iron)</td>
    <td>40</td>
    <td>+0</td>
    <td>65</td>
    <td>131</td>
  </tr>
  <tr>
    <td>9x9 = 81 (emerald)</td>
    <td>50</td>
    <td>+10</td>
    <td>85</td>
    <td>171</td>
  </tr>
</table>

---

## Range Visualizer

Includes a new button in the Beacon GUI to toggle a 3D preview of the effect's reach.

<img src="./public/range_visualizer.png" alt="Imagen" style="height:300px">

---

<p align="center">
✨ <strong>Made with ❤️ for the Minecraft Community</strong> ✨
</p>
