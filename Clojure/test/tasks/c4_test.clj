(ns tasks.c4-test
  (:require [clojure.test :refer [deftest is]]
            [tasks.c4 :refer [storage factory supply-msg notify-msg]]))

(deftest supply-test
  (let [s (storage "Ore" 0)]
    (send (:worker s) supply-msg 10)
    (await (:worker s))
    (is (= 10 @(:storage s)))))

(deftest buffer-test
  (let [s (storage "Metal" 0)
        f (factory 1 0 s "Ore" 10)
        ore (atom 5 :validator #(>= % 0))]
    (send (:worker f) notify-msg "Ore" ore 5)
    (await (:worker f))
    (is (= 0 @ore))
    (is (= 5 (get-in @(:worker f) [:buffer "Ore"])))))

(deftest insufficient-resources-test
  (let [s (storage "Metal" 0)
        f (factory 1 0 s "Ore" 10)
        ore (atom 2 :validator #(>= % 0))]
    (send (:worker f) notify-msg "Ore" ore 5)
    (await (:worker f))
    (is (= 2 @ore))
    (is (nil? (agent-error (:worker f))))))

(deftest production-test
  (let [s (storage "Metal" 0)
        f (factory 1 0 s "Ore" 10)
        ore (atom 10 :validator #(>= % 0))]
    (send (:worker f) notify-msg "Ore" ore 10)
    (await (:worker f))
    (await (:worker s))
    (is (= 0 @ore))
    (is (= 1 @(:storage s)))
    (is (= 0 (get-in @(:worker f) [:buffer "Ore"])))))