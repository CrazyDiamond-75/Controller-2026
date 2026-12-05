#!/usr/bin/env bash

# Run `git pull` in every submodule, and let them also recursively do that
# The current tree is:
# Controller
# |- Interface - KiCoOO
# |- Simulator
# As KiCoOO will probably not introduce breaking changes for now, these commands should be fine.

#cd ./interface
#git checkout main
#git pull

#cd ./KiCoOO
#git checkout main
#git pull

#cd ../../simulator
#git checkout M1-stable
#git pull

# Should now be fine, as all repos have working code on the main branch.
git submodule foreach --recursive git checkout main
git submodule foreach --recursive git pull
