-module(diff).
-export([diff/3]).

diff(F,X,H) ->
    (F(X + H) - F(X - H)) / (2 * H).