---
navigation:
  title: Stabilizer
  icon: "justdynathings:stabilizer"
  position: 3
  parent: justdynathings:other.md
item_ids:
  - justdynathings:stabilizer
---

# Stabilizer

It can revive any goo on top of it using Forge Energy

<BlockImage id="justdynathings:stabilizer" scale="4.0" p:active="false" p:facing="down" p:valid_facing="false" p:energized="false"/>

An example of Goo Stabilizer powered below a BlazeBloom Goo revitalized

<GameScene zoom="4" interactive={true}>
  <Block id="justdynathings:stabilizer" p:active="true" p:facing="down" p:valid_facing="true" p:energized="false"/>
  <Block y="1" id="justdirethings:gooblock_tier2" p:alive="true"/>
</GameScene>

Also it can be used to boost any Budding Blocks when Energized (using Time Fluid)

<GameScene zoom="4" interactive={true}>
  <Block id="justdynathings:stabilizer" p:active="true" p:facing="down" p:valid_facing="true" p:energized="true"/>
  <Block y="1" id="minecraft:budding_amethyst"/>
  <Block y="2" id="minecraft:large_amethyst_bud" p:facing="up"/>
  <Block y="1" x="1" id="minecraft:small_amethyst_bud" p:facing="east"/>
  <Block y="1" x="-1" id="minecraft:medium_amethyst_bud" p:facing="west"/>
  <Block y="1" z = "1" id="minecraft:amethyst_cluster" p:facing="south"/>
  <Block y="1" z="-1" id="minecraft:large_amethyst_bud" p:facing="north"/>
</GameScene>

<Recipe id="justdynathings:stabilizer" />

_Budding Blocks are all of the blocks that extends vanilla Budding block so it will include other modded buddings and also the Time Budding block removing the entire dimensional swapping!_

<GameScene zoom="4" interactive={true}>
  <Block id="justdynathings:stabilizer" p:active="true" p:facing="down" p:valid_facing="true" p:energized="true"/>
  <Block y="1" id="justdirethings:time_crystal_budding_block" p:stage="3"/>
  <Block y="2" id="justdirethings:time_crystal_cluster_large" p:facing="up"/>
  <Block y="1" x="1" id="justdirethings:time_crystal_cluster_small" p:facing="east"/>
  <Block y="1" x="-1" id="justdirethings:time_crystal_cluster_medium" p:facing="west"/>
  <Block y="1" z = "1" id="justdirethings:time_crystal_cluster" p:facing="south"/>
  <Block y="1" z="-1" id="justdirethings:time_crystal_cluster_large" p:facing="north"/>
</GameScene>
