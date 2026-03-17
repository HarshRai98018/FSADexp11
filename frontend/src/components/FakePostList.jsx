import { useEffect, useMemo, useState } from "react";
import axios from "axios";

function FakePostList() {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [userFilter, setUserFilter] = useState("all");

  const loadPosts = async () => {
    try {
      setLoading(true);
      setError("");
      const response = await axios.get("https://dummyjson.com/posts");
      setPosts(response.data.posts || []);
    } catch (err) {
      setError(err.message || "Unable to load posts");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadPosts();
  }, []);

  const uniqueUserIds = useMemo(() => {
    const ids = [...new Set(posts.map((post) => post.userId))];
    return ids.sort((a, b) => a - b);
  }, [posts]);

  const filteredPosts = useMemo(() => {
    if (userFilter === "all") {
      return posts;
    }
    return posts.filter((post) => String(post.userId) === userFilter);
  }, [posts, userFilter]);

  return (
    <section>
      <h2>Part C: Fake API Posts (Axios)</h2>

      <div className="toolbar">
        <label htmlFor="userFilter">Filter by userId:</label>
        <select id="userFilter" value={userFilter} onChange={(e) => setUserFilter(e.target.value)}>
          <option value="all">All</option>
          {uniqueUserIds.map((id) => (
            <option key={id} value={id}>
              User {id}
            </option>
          ))}
        </select>

        <button onClick={loadPosts}>Refresh</button>
      </div>

      {loading && <p>Loading fake API posts...</p>}
      {error && <p className="error">Error: {error}</p>}
      {!loading && !error && filteredPosts.length === 0 && <p>No posts available for selected filter.</p>}

      {!loading && !error && filteredPosts.length > 0 && (
        <div className="post-list">
          {filteredPosts.map((post) => (
            <article key={post.id} className="post-card">
              <h3>{post.title}</h3>
              <p>{post.body}</p>
              <small>User Id: {post.userId}</small>
            </article>
          ))}
        </div>
      )}
    </section>
  );
}

export default FakePostList;
