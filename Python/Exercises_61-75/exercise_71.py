class Solution:
    def simplifyPath(self, path: str) -> str:
        stack = []

        for component in path.split('/'):
            if component == '' or component == '.':
                continue

            if component == '..':
                if stack:
                    stack.pop()
            else:
                stack.append(component)

        return '/' + '/'.join(stack)


solution = Solution()
print(solution.simplifyPath("/home"))
print(solution.simplifyPath("/home//foo/"))
print(solution.simplifyPath("/home/user/Documents/../Pictures"))
print(solution.simplifyPath("/../"))
print(solution.simplifyPath("/.../a/../b/c/../d/./"))